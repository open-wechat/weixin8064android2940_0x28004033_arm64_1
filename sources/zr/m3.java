package zr;

/* loaded from: classes5.dex */
public enum m3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447102d = null;

    m3() {
    }

    @Override // zq.q
    public Object get() {
        Object k3Var = this.f447102d;
        if (k3Var == null) {
            synchronized (this) {
                k3Var = this.f447102d;
                if (k3Var == null) {
                    k3Var = new k3();
                    this.f447102d = k3Var;
                }
            }
        }
        return (k3) k3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return l3.f447096a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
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
        return "provider ".concat(k3.class.getName());
    }
}
