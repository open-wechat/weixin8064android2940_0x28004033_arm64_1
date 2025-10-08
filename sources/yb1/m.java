package yb1;

import zq.q;

/* loaded from: classes6.dex */
public enum m implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f433604d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f433604d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f433604d;
                if (jVar == null) {
                    jVar = new j();
                    this.f433604d = jVar;
                }
            }
        }
        return (j) jVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return k.f433600a;
            case "onProcess":
                return l.f433601a;
            case "creator":
                return Void.class;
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
        return "provider ".concat(j.class.getName());
    }
}
