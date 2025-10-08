package z03;

import com.tencent.mm.autogen.events.ExitTrackRoomEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum d implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f440950d = null;

    d() {
    }

    @Override // zq.q
    public Object get() {
        Object cVar = this.f440950d;
        if (cVar == null) {
            synchronized (this) {
                cVar = this.f440950d;
                if (cVar == null) {
                    cVar = new c();
                    this.f440950d = cVar;
                }
            }
        }
        return (c) cVar;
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
        return Objects.equals(obj, ExitTrackRoomEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(c.class.getName());
    }
}
