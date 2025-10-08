package zb0;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum l2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f443302d = null;

    l2() {
    }

    @Override // zq.q
    public Object get() {
        Object j2Var = this.f443302d;
        if (j2Var == null) {
            synchronized (this) {
                j2Var = this.f443302d;
                if (j2Var == null) {
                    j2Var = new j2();
                    this.f443302d = j2Var;
                }
            }
        }
        return (j2) j2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return k2.f443296a;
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
        return Objects.equals(obj, 2);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(j2.class.getName());
    }
}
