package io.github.campones76.rentalcarmanagementsystem;

import java.awt.*;

public class SystemTrayNotification {
    public static void main(String[] args) throws AWTException {
        if (!SystemTray.isSupported()) {
            System.out.println("System tray not supported!");
            return;
        }

        SystemTray tray = SystemTray.getSystemTray();
        Image image = Toolkit.getDefaultToolkit().createImage("icon.png");

        TrayIcon trayIcon = new TrayIcon(image, "Notification");
        trayIcon.setImageAutoSize(true);
        trayIcon.setToolTip("System Tray Notification");
        tray.add(trayIcon);

        trayIcon.displayMessage("Hello!", "This is a system tray notification", TrayIcon.MessageType.INFO);
    }
}