package zf4;

import com.tencent.mm.autogen.events.OpenECardEvent;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum n implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f444620d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f444620d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f444620d;
                if (lVar == null) {
                    lVar = new l();
                    this.f444620d = lVar;
                }
            }
        }
        return (l) lVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return m.f444617a;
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
        return Objects.equals(obj, OpenECardEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(l.class.getName());
    }
}
