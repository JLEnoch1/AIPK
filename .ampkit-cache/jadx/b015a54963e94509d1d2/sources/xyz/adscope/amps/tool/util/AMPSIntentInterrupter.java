package xyz.adscope.amps.tool.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class AMPSIntentInterrupter {
    private PrefixTrie trie;

    private static class InterruptHolder {
        private static final AMPSIntentInterrupter INSTANCE = new AMPSIntentInterrupter();

        private InterruptHolder() {
        }
    }

    private static class PrefixTrie {
        private TrieNode root;

        private PrefixTrie() {
            this.root = new TrieNode();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void insert(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            TrieNode trieNode = this.root;
            for (char c2 : str.toCharArray()) {
                TrieNode trieNode2 = trieNode.children.get(Character.valueOf(c2));
                if (trieNode2 == null) {
                    trieNode2 = new TrieNode();
                    trieNode.children.put(Character.valueOf(c2), trieNode2);
                }
                trieNode = trieNode2;
            }
            trieNode.isEndOfWord = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean startsWithAny(String str) {
            TrieNode trieNode = this.root;
            for (char c2 : str.toCharArray()) {
                trieNode = trieNode.children.get(Character.valueOf(c2));
                if (trieNode == null) {
                    return false;
                }
                if (trieNode.isEndOfWord) {
                    return true;
                }
            }
            return false;
        }
    }

    private static class TrieNode {
        Map<Character, TrieNode> children;
        boolean isEndOfWord;

        private TrieNode() {
            this.children = new HashMap();
            this.isEndOfWord = false;
        }
    }

    public static AMPSIntentInterrupter getInstance() {
        return InterruptHolder.INSTANCE;
    }

    private boolean interruptBlackList(Intent intent) {
        Uri data;
        if (!"android.intent.action.VIEW".equals(intent.getAction()) || (data = intent.getData()) == null || TextUtils.isEmpty(data.toString())) {
            return false;
        }
        return interruptData(data.toString());
    }

    private boolean interruptByComponentName(Context context, Intent intent) {
        if (intent.getComponent() != null) {
            return !isAppInternalIntent(context, r2);
        }
        return false;
    }

    private boolean interruptData(String str) {
        PrefixTrie prefixTrie = this.trie;
        if (prefixTrie != null) {
            return prefixTrie.startsWithAny(str);
        }
        return false;
    }

    private boolean isAppInternalIntent(Context context, ComponentName componentName) {
        return componentName.getPackageName().equals(context.getPackageName());
    }

    public void initInterrupter(List<String> list) {
        if (list == null || list.isEmpty()) {
            this.trie = null;
            return;
        }
        this.trie = new PrefixTrie();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.trie.insert(it.next());
        }
    }

    public boolean interruptRpkDeeplink(Context context, Intent intent) {
        if (context != null && intent != null) {
            try {
                if (interruptByComponentName(context, intent)) {
                    return true;
                }
                return interruptBlackList(intent);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    private AMPSIntentInterrupter() {
    }
}
