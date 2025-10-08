package zv4;

import com.tencent.mm.autogen.events.ActivateEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum i implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447714d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object hVar = this.f447714d;
        if (hVar == null) {
            synchronized (this) {
                hVar = this.f447714d;
                if (hVar == null) {
                    hVar = new h();
                    this.f447714d = hVar;
                }
            }
        }
        return (h) hVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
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
        return Objects.equals(obj, ActivateEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(h.class.getName());
    }
}
