package com.bls.rendezvous;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import com.google.firebase.auth.FirebaseAuth;

public class LoginActivity extends Activity {
    private FirebaseAuth auth;
    private EditText email, password;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        auth = FirebaseAuth.getInstance();
        if (auth.getCurrentUser() != null) {
    if (!auth.getCurrentUser().isEmailVerified()) {
        auth.getCurrentUser().sendEmailVerification();
        toast("Email de confirmation envoyé, vérifie ta boîte mail");
    }
    goMain();
    return;
}
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(60, 120, 60, 60);

        TextView title = new TextView(this);
        title.setText("RV Rendez-Vous");
        title.setTextSize(28);
        root.addView(title);

        email = new EditText(this);
        email.setHint("Email");
        root.addView(email);

        password = new EditText(this);
        password.setHint("Mot de passe");
        password.setInputType(129);
        root.addView(password);

        Button login = new Button(this);
        login.setText("Se connecter");
        login.setOnClickListener(v -> signIn());
        root.addView(login);

        Button register = new Button(this);
        register.setText("Créer un compte");
        register.setOnClickListener(v -> signUp());
        root.addView(register);

        Button guest = new Button(this);
        guest.setText("Continuer sans compte");
        guest.setOnClickListener(v -> goMain());
        root.addView(guest);

        setContentView(root);
    }

    private void signIn() {
        String e = email.getText().toString().trim();
        String p = password.getText().toString().trim();
        if (e.isEmpty() || p.isEmpty()) { toast("Remplis email et mot de passe"); return; }
        auth.signInWithEmailAndPassword(e, p)
            .addOnSuccessListener(r -> goMain())
            .addOnFailureListener(x -> toast(x.getMessage()));
    }

    private void signUp() {
        String e = email.getText().toString().trim();
        String p = password.getText().toString().trim();
        if (e.isEmpty() || p.length() < 6) { toast("Mot de passe: 6 caractères minimum"); return; }
        auth.createUserWithEmailAndPassword(e, p)
            .addOnSuccessListener(r -> {
                if (r.getUser() != null) r.getUser().sendEmailVerification();
                toast("Vérifie ton email pour confirmer ton compte");
                goMain();
            })
            .addOnFailureListener(x -> toast(x.getMessage()));
    }

    private void goMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }

    private void toast(String m) {
        Toast.makeText(this, m, Toast.LENGTH_LONG).show();
    }
}
