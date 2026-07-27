package com.baidu.bmfmap.cluster.clustering.algo;

import com.baidu.bmfmap.cluster.clustering.Cluster;
import com.baidu.bmfmap.cluster.clustering.ClusterItem;
import com.baidu.bmfmap.cluster.projection.Bounds;
import com.baidu.bmfmap.cluster.projection.Point;
import com.baidu.bmfmap.cluster.projection.SphericalMercatorProjection;
import com.baidu.bmfmap.cluster.quadtree.PointQuadTree;
import com.baidu.mapapi.model.LatLng;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class NonHierarchicalDistanceBasedAlgorithm<T extends ClusterItem> implements Algorithm<T> {
    private static final SphericalMercatorProjection PROJECTION = new SphericalMercatorProjection(1.0d);
    public static int maxDistanceAtZoom = 100;
    private final Collection<QuadItem<T>> mItems = new ArrayList();
    private final PointQuadTree<QuadItem<T>> mQuadTree = new PointQuadTree<>(0.0d, 1.0d, 0.0d, 1.0d);

    private static class QuadItem<T extends ClusterItem> implements PointQuadTree.Item, Cluster<T> {
        private final T mClusterItem;
        private final Point mPoint;
        private final LatLng mPosition;
        private Set<T> singletonSet;

        @Override // com.baidu.bmfmap.cluster.quadtree.PointQuadTree.Item
        public Point getPoint() {
            return this.mPoint;
        }

        @Override // com.baidu.bmfmap.cluster.clustering.Cluster
        public LatLng getPosition() {
            return this.mPosition;
        }

        @Override // com.baidu.bmfmap.cluster.clustering.Cluster
        public int getSize() {
            return 1;
        }

        private QuadItem(T t) {
            this.mClusterItem = t;
            LatLng position = t.getPosition();
            this.mPosition = position;
            this.mPoint = NonHierarchicalDistanceBasedAlgorithm.PROJECTION.toPoint(position);
            this.singletonSet = Collections.singleton(t);
        }

        @Override // com.baidu.bmfmap.cluster.clustering.Cluster
        public Set<T> getItems() {
            return this.singletonSet;
        }
    }

    private Bounds createBoundsFromSpan(Point point, double d) {
        double d2 = d / 2.0d;
        double d3 = point.x;
        double d4 = d3 - d2;
        double d5 = d3 + d2;
        double d6 = point.y;
        return new Bounds(d4, d5, d6 - d2, d6 + d2);
    }

    private double distanceSquared(Point point, Point point2) {
        double d = point.x;
        double d2 = point2.x;
        double d3 = (d - d2) * (d - d2);
        double d4 = point.y;
        double d5 = point2.y;
        return d3 + ((d4 - d5) * (d4 - d5));
    }

    @Override // com.baidu.bmfmap.cluster.clustering.algo.Algorithm
    public void addItem(T t) {
        QuadItem<T> quadItem = new QuadItem<>(t);
        synchronized (this.mQuadTree) {
            this.mItems.add(quadItem);
            this.mQuadTree.add(quadItem);
        }
    }

    @Override // com.baidu.bmfmap.cluster.clustering.algo.Algorithm
    public void addItems(Collection<T> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            addItem(it.next());
        }
    }

    @Override // com.baidu.bmfmap.cluster.clustering.algo.Algorithm
    public void clearItems() {
        synchronized (this.mQuadTree) {
            this.mItems.clear();
            this.mQuadTree.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.bmfmap.cluster.clustering.algo.Algorithm
    public Set<? extends Cluster<T>> getClusters(double d) {
        double dPow = (((double) maxDistanceAtZoom) / Math.pow(2.0d, (int) d)) / 256.0d;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        synchronized (this.mQuadTree) {
            for (QuadItem<T> quadItem : this.mItems) {
                if (!hashSet.contains(quadItem)) {
                    Collection<T> collectionSearch = this.mQuadTree.search(createBoundsFromSpan(quadItem.getPoint(), dPow));
                    if (collectionSearch.size() == 1) {
                        hashSet2.add(quadItem);
                        hashSet.add(quadItem);
                        map.put(quadItem, Double.valueOf(0.0d));
                    } else {
                        StaticCluster staticCluster = new StaticCluster(((QuadItem) quadItem).mClusterItem.getPosition());
                        hashSet2.add(staticCluster);
                        for (T t : collectionSearch) {
                            Double d2 = (Double) map.get(t);
                            double d3 = dPow;
                            double dDistanceSquared = distanceSquared(t.getPoint(), quadItem.getPoint());
                            if (d2 == null) {
                                map.put(t, Double.valueOf(dDistanceSquared));
                                staticCluster.add(t.mClusterItem);
                                map2.put(t, staticCluster);
                            } else if (d2.doubleValue() >= dDistanceSquared) {
                                ((StaticCluster) map2.get(t)).remove(t.mClusterItem);
                                map.put(t, Double.valueOf(dDistanceSquared));
                                staticCluster.add(t.mClusterItem);
                                map2.put(t, staticCluster);
                            }
                            dPow = d3;
                        }
                        hashSet.addAll(collectionSearch);
                        dPow = dPow;
                    }
                }
            }
        }
        return hashSet2;
    }

    @Override // com.baidu.bmfmap.cluster.clustering.algo.Algorithm
    public Collection<T> getItems() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.mQuadTree) {
            Iterator<QuadItem<T>> it = this.mItems.iterator();
            while (it.hasNext()) {
                arrayList.add(((QuadItem) it.next()).mClusterItem);
            }
        }
        return arrayList;
    }

    @Override // com.baidu.bmfmap.cluster.clustering.algo.Algorithm
    public void removeItem(T t) {
        throw new UnsupportedOperationException("NonHierarchicalDistanceBasedAlgorithm.remove not implemented");
    }
}
