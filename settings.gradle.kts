<layout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto">
    <data>
        <variable
            name="animal"
            type="com.example.av2.model.Animal" />
    </data>
    <androidx.cardview.widget.CardView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_margin="8dp"
        app:cardCornerRadius="8dp">
        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:padding="16dp">
            <TextView
                android:id="@+id/tv_animal_nome"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:text="@{animal.nome}"
                android:textSize="18sp"
                android:textStyle="bold" />
            <TextView
                android:id="@+id/tv_animal_detalhes"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:text="@{@string/animal_details(String.valueOf(animal.idade), String.valueOf(animal.cidade.ddd))}"
                android:textSize="14sp" />
        </LinearLayout>
    </androidx.cardview.widget.CardView>
</layout>
