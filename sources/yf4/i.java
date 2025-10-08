package yf4;

import java.util.Collections;
import zq.q;

/* loaded from: classes.dex */
public enum i implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f436169d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f436169d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f436169d;
                if (gVar == null) {
                    gVar = new g();
                    this.f436169d = gVar;
                }
            }
        }
        return (g) gVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return h.f436166a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(g.class.getName());
    }
}
