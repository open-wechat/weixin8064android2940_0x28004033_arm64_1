package zy;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum e implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f448182d = null;

    e() {
    }

    @Override // zq.q
    public Object get() {
        Object dVar = this.f448182d;
        if (dVar == null) {
            synchronized (this) {
                dVar = this.f448182d;
                if (dVar == null) {
                    dVar = new d();
                    this.f448182d = dVar;
                }
            }
        }
        return (d) dVar;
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
        return "provider ".concat(d.class.getName());
    }
}
