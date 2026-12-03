package cl.bennu.commons.enums;

import cl.bennu.commons.enums.base.BaseEnum;
import cl.bennu.commons.enums.base.EnumIdResolver;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;

@Getter
@JsonFormat(shape = JsonFormat.Shape.OBJECT)
public enum ProcessStatusEnum implements BaseEnum {

    //@formatter:off
    OK (1, "Ok")
    , WARNING (2, "Warning")
    , ERROR (3, "Error")
    ;
    //@formatter:on

    ProcessStatusEnum(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    private final Integer id;
    private final String name;

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ProcessStatusEnum valueOf(Object o) {
        Integer id = EnumIdResolver.extractId(o);
        return EnumIdResolver.fromId(values(), id, ProcessStatusEnum::getId);
    }

}
