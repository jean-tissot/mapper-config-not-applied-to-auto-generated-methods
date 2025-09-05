# MapperConfig not applied to auto generated mapper methods

This project reproduces a bug of Mapstruct. When defining a mapper configuration with an automatic inheritance strategy, the configuration should be applied to
the auto generated mapping methods but is not.

The mapper config class [IgnoredIdMapperConfig](src/main/java/com/example/mapper/IgnoreIdMapperConfig.java) defines a prototype mapping method which ignores the
id target field.
The mapper class [DTOMapper](src/main/java/com/example/mapper/DTOMapper.java) uses this configuration class.

The method `fromDTO` defined in the mapper successfully ignores the id field, but the auto generated `personDTOToPerson`. The consequence is that the id field
is not ignored when mapping a `List<PersonDTO>` or when mapping the owner of the `House`

See [DTOConversionTest](src/test/java/com/example/DTOConversionTest.java) to reproduce the bug.

## Alternative

It is possible to use a @Condition annotation to ignore a target field base on its name, in all the objects and sub objects.
See [IgnoredIdMapperConfig](src/main/java/com/example/mapper/IgnoreIdMapperConfig.java)
