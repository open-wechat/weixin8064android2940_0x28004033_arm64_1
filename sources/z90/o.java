package z90;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum o implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f442877d = null;

    o() {
    }

    @Override // zq.q
    public Object get() {
        Object nVar = this.f442877d;
        if (nVar == null) {
            synchronized (this) {
                nVar = this.f442877d;
                if (nVar == null) {
                    nVar = new n();
                    this.f442877d = nVar;
                }
            }
        }
        return (n) nVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
        }
        return Collections.EMPTY_LIST;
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
        return "provider ".concat(n.class.getName());
    }
}
