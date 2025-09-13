import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import javax.swing.*;
import java.awt.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

class WorkingWithCardLayoutTest {
    @Test
    public void testMainFrame() {

        WorkingWithCardLayout app=new WorkingWithCardLayout();

        Assertions.assertEquals("working with cardlayout", app.mainframe.getTitle());
        Assertions.assertEquals(500, app.mainframe.getWidth());
        Assertions.assertEquals(700, app.mainframe.getHeight());
        Assertions.assertEquals(BorderLayout.class, app.mainframe.getLayout().getClass());
        Assertions.assertEquals(true, app.mainframe.isVisible(), "Main frame should be visible");
    }
    @Test
    public void testMainCardLayout() {

        WorkingWithCardLayout app=new WorkingWithCardLayout();

        JPanel container = (JPanel) app.mainframe.getContentPane().getComponent(0);
        Assertions.assertEquals(3, container.getComponentCount());

        JLabel label1 = (JLabel) ((JPanel) container.getComponent(0)).getComponent(0);
        Assertions.assertEquals("cardone", label1.getText());

        Color bg1 = ((JPanel) container.getComponent(0)).getBackground();
        Assertions.assertEquals(Color.RED, bg1);

        JPanel buttonPanel = (JPanel) app.mainframe.getContentPane().getComponent(1);
        JButton prevButton = (JButton) buttonPanel.getComponent(0);
        JButton nextButton = (JButton) buttonPanel.getComponent(1);

        Assertions.assertEquals("see previous pane", prevButton.getText());
        Assertions.assertEquals("see next pane", nextButton.getText());

        JPanel container2 = (JPanel) app.mainframe.getContentPane().getComponent(0);
        JButton nextButton2 = (JButton) ((JPanel) app.mainframe.getContentPane().getComponent(1)).getComponent(1);

        Assertions.assertTrue(container2.getComponent(0).isVisible());

        nextButton2.doClick();
        Assertions.assertTrue(container2.getComponent(1).isVisible());

        Assertions.assertTrue(app.mainframe.isVisible());
        Assertions.assertEquals("working with cardlayout", app.mainframe.getTitle());

    }

}

