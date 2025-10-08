package z90;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum q implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f442881d = null;

    q() {
    }

    @Override // zq.q
    public Object get() {
        Object pVar = this.f442881d;
        if (pVar == null) {
            synchronized (this) {
                pVar = this.f442881d;
                if (pVar == null) {
                    pVar = new p();
                    this.f442881d = pVar;
                }
            }
        }
        return (p) pVar;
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
        return "provider ".concat(p.class.getName());
    }
}
