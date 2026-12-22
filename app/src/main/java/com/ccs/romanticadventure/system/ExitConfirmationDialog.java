package com.ccs.romanticadventure.system;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

import android.app.Activity;

public class ExitConfirmationDialog {

    public static void showExitConfirmationDialog(Context context) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage("Ви впевнені, що хочете вийти?");
        builder.setPositiveButton("Так", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // Тут можна додати просто finish(), а не створювати функцію exit
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
            }
        });
        builder.setNegativeButton("Скасувати", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // Закриваємо діалогове вікно
                dialog.dismiss();
            }
        });
        //показуємо діалогове вікно, яке запитує вихід
        builder.show();
    }
}
