package zr;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum y5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447188d = null;

    y5() {
    }

    @Override // zq.q
    public Object get() {
        Object w5Var = this.f447188d;
        if (w5Var == null) {
            synchronized (this) {
                w5Var = this.f447188d;
                if (w5Var == null) {
                    w5Var = new w5();
                    this.f447188d = w5Var;
                }
            }
        }
        return (w5) w5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return x5.f447181a;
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
        return Objects.equals(obj, "wxareddot");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(w5.class.getName());
    }
}
