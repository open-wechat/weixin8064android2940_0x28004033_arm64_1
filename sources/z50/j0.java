package z50;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum j0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f441956d = null;

    j0() {
    }

    @Override // zq.q
    public Object get() {
        Object h0Var = this.f441956d;
        if (h0Var == null) {
            synchronized (this) {
                h0Var = this.f441956d;
                if (h0Var == null) {
                    h0Var = new h0();
                    this.f441956d = h0Var;
                }
            }
        }
        return (h0) h0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return i0.f441952a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, 520) || Objects.equals(obj, 769) || Objects.equals(obj, 940) || Objects.equals(obj, 6473);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(h0.class.getName());
    }
}
