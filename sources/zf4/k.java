package zf4;

import com.tencent.mm.autogen.events.ECardJsApiCheckEvent;
import java.util.Objects;
import zq.q;

/* loaded from: classes.dex */
public enum k implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f444616d = null;

    k() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f444616d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f444616d;
                if (iVar == null) {
                    iVar = new i();
                    this.f444616d = iVar;
                }
            }
        }
        return (i) iVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return j.f444613a;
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
        return Objects.equals(obj, ECardJsApiCheckEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(i.class.getName());
    }
}
