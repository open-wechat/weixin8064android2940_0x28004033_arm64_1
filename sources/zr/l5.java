package zr;

/* loaded from: classes5.dex */
public enum l5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447099d = null;

    l5() {
    }

    @Override // zq.q
    public Object get() {
        Object j5Var = this.f447099d;
        if (j5Var == null) {
            synchronized (this) {
                j5Var = this.f447099d;
                if (j5Var == null) {
                    j5Var = new j5();
                    this.f447099d = j5Var;
                }
            }
        }
        return (j5) j5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return k5.f447089a;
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
        return "provider ".concat(j5.class.getName());
    }
}
