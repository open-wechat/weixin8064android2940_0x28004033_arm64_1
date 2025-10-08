package zr;

/* loaded from: classes5.dex */
public enum h6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447073d = null;

    h6() {
    }

    @Override // zq.q
    public Object get() {
        Object f6Var = this.f447073d;
        if (f6Var == null) {
            synchronized (this) {
                f6Var = this.f447073d;
                if (f6Var == null) {
                    f6Var = new f6();
                    this.f447073d = f6Var;
                }
            }
        }
        return (f6) f6Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return g6.f447059a;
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
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(f6.class.getName());
    }
}
