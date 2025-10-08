package za4;

import di5.l;
import gp3.q;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.h0;
import wk5.n0;

/* loaded from: classes11.dex */
public final class a implements q {

    /* renamed from: d, reason: collision with root package name */
    public final q f443188d;

    /* renamed from: e, reason: collision with root package name */
    public final String f443189e;

    /* renamed from: f, reason: collision with root package name */
    public final l f443190f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.a f443191g;

    /* renamed from: h, reason: collision with root package name */
    public final List f443192h;

    public a(q qVar, String itemName, l onWrite, di5.a onExit) {
        o.g(itemName, "itemName");
        o.g(onWrite, "onWrite");
        o.g(onExit, "onExit");
        this.f443188d = qVar;
        this.f443189e = itemName;
        this.f443190f = onWrite;
        this.f443191g = onExit;
        this.f443192h = new ArrayList();
    }

    @Override // gp3.q
    public q enterParent(String name) {
        o.g(name, "name");
        ((ArrayList) this.f443192h).add(name);
        return this;
    }

    @Override // gp3.q
    public q exitParent(String name) {
        o.g(name, "name");
        List list = this.f443192h;
        if (!list.isEmpty()) {
            h0.D(list);
            return this;
        }
        this.f443191g.invoke();
        return this.f443188d;
    }

    @Override // gp3.q
    public void writeAttr(String key, String value) {
        o.g(key, "key");
        o.g(value, "value");
    }

    @Override // gp3.q
    public void writeText(String text) {
        o.g(text, "text");
        List list = this.f443192h;
        if (((ArrayList) list).isEmpty()) {
            return;
        }
        if (!n0.K(text)) {
            Object objI0 = ph5.n0.i0(list);
            String str = this.f443189e;
            if (!o.b(objI0, str)) {
                if (!(str.length() == 0)) {
                    return;
                }
            }
            this.f443190f.invoke(text);
        }
    }
}
