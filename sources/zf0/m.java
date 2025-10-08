package zf0;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum m implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f444528d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f444528d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f444528d;
                if (lVar == null) {
                    lVar = new l();
                    this.f444528d = lVar;
                }
            }
        }
        return (l) lVar;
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
        return "provider ".concat(l.class.getName());
    }
}
