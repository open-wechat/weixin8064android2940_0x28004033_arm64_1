package yk4;

import com.tencent.mm.autogen.events.ScanQrcodeExtDeviceLoginEvent;
import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum k implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f437507d = null;

    k() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f437507d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f437507d;
                if (jVar == null) {
                    jVar = new j();
                    this.f437507d = jVar;
                }
            }
        }
        return (j) jVar;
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
        return Objects.equals(obj, ScanQrcodeExtDeviceLoginEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(j.class.getName());
    }
}
