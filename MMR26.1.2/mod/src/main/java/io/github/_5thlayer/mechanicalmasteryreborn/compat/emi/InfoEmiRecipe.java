// SPDX-FileCopyrightText: 2026 5thlayer
// SPDX-License-Identifier: MIT

package io.github._5thlayer.mechanicalmasteryreborn.compat.emi;

import java.util.List;

import dev.emi.emi.api.recipe.EmiInfoRecipe;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.recipe.VanillaEmiRecipeCategories;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

/**
 * EMI's own info page, {@link EmiInfoRecipe}, made only when EMI first lays it out (#379). Its constructor measures its
 * text, which the game allows only on the render thread, while EMI registers plugins on a thread of its own; EMI asks
 * a recipe for its size and its widgets only to show it, on the render thread.
 */
final class InfoEmiRecipe implements EmiRecipe {

    private final List<EmiStack> about;
    private final List<Component> text;
    private final Identifier id;
    /** Null until first shown; only the render thread touches it. */
    private EmiInfoRecipe page;

    InfoEmiRecipe(List<EmiStack> about, List<Component> text, Identifier id) {
        this.about = List.copyOf(about);
        this.text = List.copyOf(text);
        this.id = id;
    }

    private EmiInfoRecipe page() {
        if (page == null) {
            page = new EmiInfoRecipe(List.copyOf(about), text, id);
        }
        return page;
    }

    @Override
    public EmiRecipeCategory getCategory() {
        return VanillaEmiRecipeCategories.INFO;
    }

    @Override
    public Identifier getId() {
        return id;
    }

    @Override
    public List<EmiIngredient> getInputs() {
        return List.copyOf(about);
    }

    @Override
    public List<EmiStack> getOutputs() {
        return about;
    }

    @Override
    public boolean supportsRecipeTree() {
        return false;
    }

    @Override
    public int getDisplayWidth() {
        return page().getDisplayWidth();
    }

    @Override
    public int getDisplayHeight() {
        return page().getDisplayHeight();
    }

    @Override
    public void addWidgets(WidgetHolder widgets) {
        page().addWidgets(widgets);
    }
}
