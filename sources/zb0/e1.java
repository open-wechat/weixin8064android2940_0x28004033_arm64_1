package zb0;

/* loaded from: classes5.dex */
public enum e1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f443273d = null;

    e1() {
    }

    @Override // zq.q
    public Object get() {
        Object c1Var = this.f443273d;
        if (c1Var == null) {
            synchronized (this) {
                c1Var = this.f443273d;
                if (c1Var == null) {
                    c1Var = new c1();
                    this.f443273d = c1Var;
                }
            }
        }
        return (c1) c1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return d1.f443270a;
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
        return "provider ".concat(c1.class.getName());
    }
}
