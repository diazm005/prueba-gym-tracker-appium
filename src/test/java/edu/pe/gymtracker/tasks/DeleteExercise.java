package edu.pe.gymtracker.tasks;

import edu.pe.gymtracker.ui.ExerciseForm;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class DeleteExercise implements Task {

    private final String nombre;

    public DeleteExercise(String nombre) {
        this.nombre = nombre;
    }

    public static DeleteExercise named(String nombre) {
        return new DeleteExercise(nombre);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ExerciseForm.exerciseInList(nombre),
                        WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Click.on(ExerciseForm.exerciseInList(nombre))
        );
        actor.attemptsTo(
                WaitUntil.the(ExerciseForm.DELETE_BUTTON,
                        WebElementStateMatchers.isVisible()).forNoMoreThan(5).seconds(),
                Click.on(ExerciseForm.DELETE_BUTTON)
        );
    }
}