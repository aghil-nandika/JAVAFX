package com.jfxapp.jfxapp.service;

public class DashHandler {
    private boolean textView = true;

    // ini dashHandler yang menghandle logic yang ada di controller. jadi controller isinya bersih.
    public String getToggleText(){
        String result = textView
                ? "JavaFX Template criz!"
                : "";
        textView = !textView;
        return result;
    }
}
