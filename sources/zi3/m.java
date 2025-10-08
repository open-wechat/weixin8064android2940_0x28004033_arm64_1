package zi3;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum m implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f445089d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f445089d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f445089d;
                if (kVar == null) {
                    kVar = new k();
                    this.f445089d = kVar;
                }
            }
        }
        return (k) kVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return l.f445086a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(k.class.getName());
    }
}
