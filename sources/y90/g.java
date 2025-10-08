package y90;

import com.tencent.mm.autogen.events.ExtStepCountEvent;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum g implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f432956d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f432956d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f432956d;
                if (eVar == null) {
                    eVar = new e();
                    this.f432956d = eVar;
                }
            }
        }
        return (e) eVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return f.f432953a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, ExtStepCountEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e.class.getName());
    }
}
