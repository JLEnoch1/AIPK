package com.bytedance.sdk.component.oq.j;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class j<T> implements BlockingQueue<T> {
    private final BlockingQueue<T> j;

    public j(BlockingQueue blockingQueue) {
        if (blockingQueue == null) {
            this.j = new SynchronousQueue();
        } else {
            this.j = blockingQueue;
        }
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Queue, java.util.Collection
    public boolean add(T t) {
        return this.j.add(t);
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        return this.j.addAll(collection);
    }

    @Override // java.util.Collection
    public void clear() {
        this.j.clear();
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Collection
    public boolean contains(Object obj) {
        return this.j.contains(obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.j.containsAll(collection);
    }

    public int cw() {
        return this.j.size();
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection collection) {
        return this.j.drainTo(collection);
    }

    @Override // java.util.Queue
    public T element() {
        return this.j.element();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.j.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.j.iterator();
    }

    public final String j() {
        return this.j.getClass().getName();
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Queue
    public boolean offer(T t) {
        return this.j.offer(t);
    }

    @Override // java.util.Queue
    public T peek() {
        return this.j.peek();
    }

    @Override // java.util.concurrent.BlockingQueue
    public T poll(long j, TimeUnit timeUnit) throws InterruptedException {
        try {
            return this.j.poll(j, timeUnit);
        } catch (IllegalMonitorStateException unused) {
            return null;
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(T t) throws InterruptedException {
        this.j.put(t);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return this.j.remainingCapacity();
    }

    @Override // java.util.Queue
    public T remove() {
        return this.j.remove();
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        return this.j.removeAll(collection);
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        return this.j.retainAll(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return cw();
    }

    @Override // java.util.concurrent.BlockingQueue
    public T take() throws InterruptedException {
        return this.j.take();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return new Object[0];
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length > 0) {
            tArr[0] = null;
        }
        return tArr;
    }

    public final BlockingQueue xt() {
        return this.j;
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection collection, int i) {
        return this.j.drainTo(collection, i);
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(T t, long j, TimeUnit timeUnit) throws InterruptedException {
        return this.j.offer(t, j, timeUnit);
    }

    @Override // java.util.Queue
    public T poll() {
        return this.j.poll();
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Collection
    public boolean remove(Object obj) {
        return this.j.remove(obj);
    }
}
