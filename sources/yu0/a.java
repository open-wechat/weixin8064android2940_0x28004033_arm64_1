package yu0;

import mn0.i;
import on0.f;
import rj.j;

/* loaded from: classes9.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final j f439711a;

    public a(int i16) {
        this.f439711a = new i(i16);
    }

    public final Object a(Object obj, Object obj2) {
        j jVar = this.f439711a;
        if (jVar != null) {
            return ((f) jVar).put(obj, obj2);
        }
        throw new NullPointerException("mData == null");
    }

    public final synchronized String toString() {
        j jVar;
        jVar = this.f439711a;
        if (jVar == null) {
            throw new NullPointerException("mData == null");
        }
        return jVar.toString();
    }
}
