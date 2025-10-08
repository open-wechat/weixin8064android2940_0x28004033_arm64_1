package zb0;

/* loaded from: classes5.dex */
public enum p1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f443313d = null;

    p1() {
    }

    @Override // zq.q
    public Object get() {
        Object n1Var = this.f443313d;
        if (n1Var == null) {
            synchronized (this) {
                n1Var = this.f443313d;
                if (n1Var == null) {
                    n1Var = new n1();
                    this.f443313d = n1Var;
                }
            }
        }
        return (n1) n1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return o1.f443307a;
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
        return "provider ".concat(n1.class.getName());
    }
}
