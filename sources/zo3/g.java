package zo3;

import java.util.Collections;
import zq.q;

/* loaded from: classes4.dex */
public enum g implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f446523d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f446523d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f446523d;
                if (eVar == null) {
                    eVar = new e();
                    this.f446523d = eVar;
                }
            }
        }
        return (e) eVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return f.f446520a;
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
        return "provider ".concat(e.class.getName());
    }
}
