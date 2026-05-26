package gui;

import javax.swing.JInternalFrame;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

public abstract class ConfirmCloseInternalFrame extends JInternalFrame {

    public ConfirmCloseInternalFrame(String title, boolean resizable, boolean closable,
                                     boolean maximizable, boolean iconifiable) {
        super(title, resizable, closable, maximizable, iconifiable);

        addInternalFrameListener(new InternalFrameAdapter() {
            @Override
            public void internalFrameClosing(InternalFrameEvent e) {
                if (CloseConfirmationDialog.confirmClose(ConfirmCloseInternalFrame.this, getTitle())) {
                    setDefaultCloseOperation(DISPOSE_ON_CLOSE);
                    dispose();
                } else {
                    setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
                }
            }
        });
    }
}