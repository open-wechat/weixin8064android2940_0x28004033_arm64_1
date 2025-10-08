package zd0;

import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum i implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f443554d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object fVar = this.f443554d;
        if (fVar == null) {
            synchronized (this) {
                fVar = this.f443554d;
                if (fVar == null) {
                    fVar = new f();
                    this.f443554d = fVar;
                }
            }
        }
        return (f) fVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return g.f443550a;
            case "onProcess":
                return h.f443551a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(f.class.getName());
    }
}
