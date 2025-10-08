package z22;

import java.util.Collections;

/* loaded from: classes.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f441248d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f441248d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f441248d;
                if (obj == null) {
                    obj = u.f441242d;
                    this.f441248d = obj;
                }
            }
        }
        return (u) obj;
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
        return "provider ".concat(u.class.getName());
    }
}
