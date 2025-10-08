package zr;

/* loaded from: classes5.dex */
public enum s3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447142d = null;

    s3() {
    }

    @Override // zq.q
    public Object get() {
        Object q3Var = this.f447142d;
        if (q3Var == null) {
            synchronized (this) {
                q3Var = this.f447142d;
                if (q3Var == null) {
                    q3Var = new q3();
                    this.f447142d = q3Var;
                }
            }
        }
        return (q3) q3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return r3.f447138a;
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
        return "provider ".concat(q3.class.getName());
    }
}
