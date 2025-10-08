package zb0;

import java.util.Objects;

/* loaded from: classes4.dex */
public enum i2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f443292d = null;

    i2() {
    }

    @Override // zq.q
    public Object get() {
        Object g2Var = this.f443292d;
        if (g2Var == null) {
            synchronized (this) {
                g2Var = this.f443292d;
                if (g2Var == null) {
                    g2Var = new g2();
                    this.f443292d = g2Var;
                }
            }
        }
        return (g2) g2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return h2.f443289a;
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
        return Objects.equals(obj, "hijackconfig");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(g2.class.getName());
    }
}
