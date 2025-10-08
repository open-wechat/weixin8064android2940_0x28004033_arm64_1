package zx2;

import java.util.Collections;
import zq.q;

/* loaded from: classes4.dex */
public enum h implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447895d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object fVar = this.f447895d;
        if (fVar == null) {
            synchronized (this) {
                fVar = this.f447895d;
                if (fVar == null) {
                    fVar = new f();
                    this.f447895d = fVar;
                }
            }
        }
        return (f) fVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return g.f447892a;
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
        return "provider ".concat(f.class.getName());
    }
}
