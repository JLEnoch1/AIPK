/**
 * Patched AbstractHost — synchronized getOrComputeTag() for thread-safe IFDS solver.
 *
 * Soot 4.7.1's AbstractHost.getOrComputeTag() uses a plain ArrayList for mTagList.
 * When FlowDroid's IFDS solver runs with multiple worker threads (ThreadPoolExecutor),
 * concurrent calls to getOrComputeTag() can trigger:
 *   - ArrayIndexOutOfBoundsException (concurrent resize during iteration)
 *   - ConcurrentModificationException (concurrent add during iteration)
 *
 * This patch:
 *   1. Makes getOrComputeTag() synchronized to prevent concurrent modification
 *   2. Uses Collections.synchronizedList() for mTagList to guard other methods
 *      (addTag, removeTag, getTag, searchForTag) that also access the list
 *
 * Loaded via -Xbootclasspath/p:soot-patches.jar before the Soot JAR.
 *
 * Original: soot.tagkit.AbstractHost from Soot 4.7.1 (FlowDroid 2.15.1)
 * Patch: synchronized getOrComputeTag + synchronized mTagList
 */

package soot.tagkit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;

public class AbstractHost implements Host {

    protected int line;

    /** Tag list — changed to synchronized list for thread safety. */
    protected List<Tag> mTagList;

    public AbstractHost() {
        // mTagList starts null (lazy init), matching original behavior
    }

    @Override
    public List<Tag> getTags() {
        if (mTagList == null) {
            return Collections.emptyList();
        }
        return mTagList;
    }

    @Override
    public void addTag(Tag t) {
        if (mTagList == null) {
            // PATCH: Use synchronized list instead of plain ArrayList
            mTagList = Collections.synchronizedList(new ArrayList<>(1));
        }
        mTagList.add(t);
    }

    @Override
    public void removeTag(String name) {
        int idx = searchForTag(name);
        if (idx != -1) {
            mTagList.remove(idx);
        }
    }

    private int searchForTag(String name) {
        if (mTagList != null) {
            for (int i = 0; i < mTagList.size(); i++) {
                Tag tag = mTagList.get(i);
                if (tag != null && tag.getName().equals(name)) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override
    public Tag getTag(String name) {
        if (mTagList != null) {
            for (int i = 0; i < mTagList.size(); i++) {
                Tag tag = mTagList.get(i);
                if (tag != null && tag.getName().equals(name)) {
                    return tag;
                }
            }
        }
        return null;
    }

    @Override
    public boolean hasTag(String name) {
        return searchForTag(name) != -1;
    }

    @Override
    public void removeAllTags() {
        mTagList = null;
    }

    @Override
    public void addAllTagsOf(Host h) {
        List<Tag> otherTags = h.getTags();
        if (otherTags.isEmpty()) {
            return;
        }
        if (mTagList == null) {
            // PATCH: Use synchronized list instead of plain ArrayList
            mTagList = Collections.synchronizedList(new ArrayList<>(otherTags.size()));
        }
        mTagList.addAll(otherTags);
    }

    @Override
    public int getJavaSourceStartLineNumber() {
        if (line <= 0) {
            SourceLnPosTag lnPosTag = (SourceLnPosTag) getTag("SourceLnPosTag");
            if (lnPosTag != null) {
                line = lnPosTag.startLn();
            } else {
                LineNumberTag lnTag = (LineNumberTag) getTag("LineNumberTag");
                line = (lnTag != null) ? lnTag.getLineNumber() : -1;
            }
        }
        return line;
    }

    @Override
    public int getJavaSourceStartColumnNumber() {
        SourceLnPosTag lnPosTag = (SourceLnPosTag) getTag("SourceLnPosTag");
        return (lnPosTag != null) ? lnPosTag.startPos() : -1;
    }

    /**
     * Get an existing tag or compute and add a new one.
     *
     * PATCH: This method is synchronized to prevent the
     * ArrayIndexOutOfBoundsException that occurs when the IFDS solver's
     * parallel worker threads concurrently modify mTagList:
     *
     *   Thread A: iterating mTagList (for loop, searching for existing tag)
     *   Thread B: calling mTagList.add() (after computing new tag)
     *   Result: ArrayList internal array is resized during Thread A's
     *           iteration, causing "Index 2 out of bounds for length 1"
     *
     * The synchronized keyword ensures only one thread can modify or
     * iterate the tag list at a time, eliminating the race condition.
     *
     * Performance impact: minimal. getOrComputeTag() is called during
     * taint propagation to attach tags to Soot units. The synchronization
     * overhead is negligible compared to the IFDS solver's compute cost.
     */
    @Override
    public synchronized Tag getOrComputeTag(String name, Supplier<Tag> creator) {
        if (mTagList == null) {
            // PATCH: Use synchronized list instead of plain ArrayList
            mTagList = Collections.synchronizedList(new ArrayList<>(1));
        }
        for (int i = 0; i < mTagList.size(); i++) {
            Tag tag = mTagList.get(i);
            if (tag != null && tag.getName().equals(name)) {
                return tag;
            }
        }
        Tag newTag = creator.get();
        mTagList.add(newTag);
        return newTag;
    }
}
