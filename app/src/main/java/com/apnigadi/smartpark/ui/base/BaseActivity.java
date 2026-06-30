package com.apnigadi.smartpark.ui.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public abstract class BaseActivity<VB extends ViewBinding> extends AppCompatActivity {

    protected VB binding;
    private AlertDialog progressDialog;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = inflateBinding(getLayoutInflater());
        setContentView(binding.getRoot());

        setupProgressDialog();
        init();
    }

    protected abstract VB inflateBinding(LayoutInflater inflater);

    protected abstract void init();

    private void setupProgressDialog() {
        ProgressBar progressBar = new ProgressBar(this);
        progressBar.setPadding(40, 40, 40, 40);

        progressDialog = new MaterialAlertDialogBuilder(this)
                .setView(progressBar)
                .setCancelable(false)
                .setMessage("Please wait...")
                .create();
    }

    protected void showLoading(boolean show) {
        if (show) {
            if (!progressDialog.isShowing()) {
                progressDialog.show();
            }
        } else {
            if (progressDialog.isShowing()) {
                progressDialog.dismiss();
            }
        }
    }

    protected void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
