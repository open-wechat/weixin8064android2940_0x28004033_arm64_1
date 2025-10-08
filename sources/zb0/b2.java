package zb0;

/* loaded from: classes5.dex */
public enum b2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f443264d = null;

    b2() {
    }

    @Override // zq.q
    public Object get() {
        Object z1Var = this.f443264d;
        if (z1Var == null) {
            synchronized (this) {
                z1Var = this.f443264d;
                if (z1Var == null) {
                    z1Var = new z1();
                    this.f443264d = z1Var;
                }
            }
        }
        return (z1) z1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return a2.f443255a;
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
        return "provider ".concat(z1.class.getName());
    }
}
