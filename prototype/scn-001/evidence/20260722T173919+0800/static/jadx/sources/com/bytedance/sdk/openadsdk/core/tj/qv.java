package com.bytedance.sdk.openadsdk.core.tj;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.xt.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class qv {
    private boolean az;
    private String f;
    private String i;
    private View jy;
    private String mi;
    private int v;
    private View ws;
    private float j = -1.0f;
    private float xt = -1.0f;
    private float cw = -1.0f;
    private float r = -1.0f;
    private long up = -1;
    private long m = -1;
    private int ae = -1;
    private int tl = -1;
    private int g = -1024;
    private boolean oq = true;
    private int qv = 0;
    private int vl = 0;
    private boolean av = false;
    private int w = -1;
    private SparseArray<r.j> kt = new SparseArray<>();
    private List<Integer> tj = new ArrayList();

    public View ae() {
        return this.ws;
    }

    public float av() {
        return this.cw;
    }

    public float az() {
        return this.xt;
    }

    public int cw() {
        return this.tl;
    }

    public int g() {
        return this.vl;
    }

    public float i() {
        return this.r;
    }

    public boolean j() {
        return this.v == 2;
    }

    public long jy() {
        return this.m;
    }

    public String kt() {
        return this.mi;
    }

    public View m() {
        return this.jy;
    }

    public int mi() {
        return this.w;
    }

    public SparseArray<r.j> oq() {
        return this.kt;
    }

    public List<Integer> qv() {
        return this.tj;
    }

    public int r() {
        return this.g;
    }

    public String tj() {
        return this.f;
    }

    public int tl() {
        return this.qv;
    }

    public boolean up() {
        return this.oq;
    }

    public long vl() {
        return this.up;
    }

    public String w() {
        return this.i;
    }

    public float ws() {
        return this.j;
    }

    public int xt() {
        return this.ae;
    }

    public void ae(int i) {
        this.w = i;
    }

    public void cw(int i) {
        this.tl = i;
    }

    public void j(int i) {
        this.v = i;
    }

    public void m(int i) {
        this.vl = i;
    }

    public void r(int i) {
        this.g = i;
    }

    public void up(int i) {
        this.qv = i;
    }

    public void xt(int i) {
        this.ae = i;
    }

    public void cw(float f) {
        this.cw = f;
    }

    public void j(boolean z) {
        this.oq = z;
    }

    public void r(float f) {
        this.r = f;
    }

    public void xt(View view) {
        this.ws = (View) new WeakReference(view).get();
    }

    public void cw(boolean z) {
        this.av = z;
    }

    public void j(View view) {
        this.jy = (View) new WeakReference(view).get();
    }

    public void xt(long j) {
        this.m = j;
    }

    public void cw(String str) {
        this.f = str;
    }

    public void j(SparseArray<r.j> sparseArray) {
        this.kt = sparseArray;
    }

    public void xt(float f) {
        this.xt = f;
    }

    public void j(long j) {
        this.up = j;
    }

    public void xt(boolean z) {
        this.az = z;
    }

    public void j(float f) {
        this.j = f;
    }

    public void xt(String str) {
        this.mi = str;
    }

    public void j(String str) {
        this.i = str;
    }
}
