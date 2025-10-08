package zt;

/* loaded from: classes5.dex */
public enum c implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447326d = null;

    c() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f447326d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f447326d;
                if (aVar == null) {
                    aVar = new a();
                    this.f447326d = aVar;
                }
            }
        }
        return (a) aVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return b.f447322a;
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
        return "provider ".concat(a.class.getName());
    }
}
