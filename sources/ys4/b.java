package ys4;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class b implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public int f439221d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONArray f439222e;

    public b(JSONArray jSONArray) {
        this.f439222e = jSONArray;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f439221d < this.f439222e.length();
    }

    @Override // java.util.Iterator
    public Object next() throws JSONException {
        Object obj = this.f439222e.get(this.f439221d);
        this.f439221d++;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
