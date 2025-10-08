package zr1;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.n3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class h implements n3 {
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Iterator it = ((ArrayList) i.f447208c).iterator();
        boolean zHandleMessage = false;
        while (it.hasNext() && !(zHandleMessage = ((n3) it.next()).handleMessage(message))) {
        }
        return zHandleMessage;
    }
}
