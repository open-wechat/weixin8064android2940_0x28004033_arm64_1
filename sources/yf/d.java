package yf;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public enum d {
    MP4(0),
    /* JADX INFO: Fake field, exist only in values array */
    MOV(1),
    /* JADX INFO: Fake field, exist only in values array */
    MP3(2),
    /* JADX INFO: Fake field, exist only in values array */
    M4A(3);


    /* renamed from: f, reason: collision with root package name */
    public static final Map f435280f = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final int f435282d;

    static {
        for (d dVar : values()) {
            ((HashMap) f435280f).put(Integer.valueOf(dVar.f435282d), dVar);
        }
    }

    d(int i16) {
        this.f435282d = i16;
    }
}
