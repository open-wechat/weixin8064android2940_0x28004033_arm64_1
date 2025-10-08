package zc;

import com.tencent.mm.plugin.webview.luggage.b4;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class v extends LinkedList {

    /* renamed from: d */
    public final /* synthetic */ w f443455d;

    public v(w wVar, m mVar) {
        this.f443455d = wVar;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
    public boolean add(Object obj) {
        boolean zAdd = super.add(obj);
        if (zAdd) {
            this.f443455d.d();
        }
        return zAdd;
    }

    @Override // java.util.LinkedList, java.util.Deque
    public Object pop() {
        Object objPop = super.pop();
        ((b4) this.f443455d).k();
        return objPop;
    }

    @Override // java.util.LinkedList, java.util.Deque
    public void push(Object obj) {
        super.push(obj);
        this.f443455d.d();
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public Object remove(int i16) {
        Object objRemove = super.remove(i16);
        ((b4) this.f443455d).k();
        return objRemove;
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        super.add(i16, obj);
        this.f443455d.d();
    }
}
