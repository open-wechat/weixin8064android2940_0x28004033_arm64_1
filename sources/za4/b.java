package za4;

import di5.l;
import gp3.q;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes11.dex */
public final class b implements q {

    /* renamed from: d, reason: collision with root package name */
    public final q f443193d;

    /* renamed from: e, reason: collision with root package name */
    public final String f443194e;

    /* renamed from: f, reason: collision with root package name */
    public final l f443195f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.a f443196g;

    public b(q parent, String itemTagName, l onCreate, di5.a onExit) {
        o.g(parent, "parent");
        o.g(itemTagName, "itemTagName");
        o.g(onCreate, "onCreate");
        o.g(onExit, "onExit");
        this.f443193d = parent;
        this.f443194e = itemTagName;
        this.f443195f = onCreate;
        this.f443196g = onExit;
    }

    @Override // gp3.q
    public q enterParent(String name) {
        o.g(name, "name");
        String str = this.f443194e;
        return (!(n0.K(str) ^ true) || o.b(name, str)) ? (q) this.f443195f.invoke(this) : this;
    }

    @Override // gp3.q
    public q exitParent(String name) {
        o.g(name, "name");
        this.f443196g.invoke();
        return this.f443193d;
    }

    @Override // gp3.q
    public void writeAttr(String key, String value) {
        o.g(key, "key");
        o.g(value, "value");
    }

    @Override // gp3.q
    public void writeText(String text) {
        o.g(text, "text");
    }
}
