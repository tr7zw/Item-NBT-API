package de.tr7zw.changeme.nbtapi.utils.nmsmappings;

import java.lang.reflect.Method;
import java.util.Objects;
import java.util.Optional;

import com.mojang.serialization.DataResult;
import de.tr7zw.changeme.nbtapi.NBTReflectionUtil;
import de.tr7zw.changeme.nbtapi.NbtApiException;

public class CodecHelper {

    private static final Method GET_RESULT;

    static {
        try {
            GET_RESULT = DataResult.class.getDeclaredMethod("result");
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static Object convertItemStackToNbt(Object itemStack) {
        DataResult<?> result = null;
        try {
            result = NBTReflectionUtil.itemstack_codec.encodeStart(NBTReflectionUtil.nbtRegistryOps, itemStack);
            Objects.requireNonNull(result);
            return ((Optional<?>) GET_RESULT.invoke(result)).get();
        } catch (Exception e) {
            throw new NbtApiException("Failed to convert ItemStack to NBT. " + result + " " + itemStack, e);
        }
    }
    
    public static Object convertNbtToItemStack(Object nbt) {
        DataResult<?> result = null;
        try {
            result = NBTReflectionUtil.itemstack_codec.parse(NBTReflectionUtil.nbtRegistryOps, nbt);
            Objects.requireNonNull(result);
            return ((Optional<?>) GET_RESULT.invoke(result)).get();
        } catch (Exception e) {
            throw new NbtApiException("Failed to convert NBT to ItemStack. " + result + " " + nbt, e);
        }
    }
}
