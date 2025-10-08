package zr;

/* loaded from: classes5.dex */
public enum p3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447126d = null;

    p3() {
    }

    @Override // zq.q
    public Object get() {
        Object n3Var = this.f447126d;
        if (n3Var == null) {
            synchronized (this) {
                n3Var = this.f447126d;
                if (n3Var == null) {
                    n3Var = new n3();
                    this.f447126d = n3Var;
                }
            }
        }
        return (n3) n3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return o3.f447114a;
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
        return "provider ".concat(n3.class.getName());
    }
}
