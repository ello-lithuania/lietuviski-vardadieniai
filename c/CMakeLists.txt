if(ESP_PLATFORM)
    idf_component_register(SRCS "vardadieniai.c" INCLUDE_DIRS "include")
else()
    cmake_minimum_required(VERSION 3.10)
    project(vardadieniai VERSION 1.0.0 LANGUAGES C)
    set(CMAKE_C_STANDARD 99)
    option(VARDADIENIAI_BUILD_TESTS "Build the test program" ON)

    add_library(vardadieniai vardadieniai.c)
    target_include_directories(vardadieniai PUBLIC
        $<BUILD_INTERFACE:${CMAKE_CURRENT_SOURCE_DIR}/include>
        $<INSTALL_INTERFACE:include>)
    if(MSVC)
        target_compile_options(vardadieniai PRIVATE /utf-8)
    endif()

    if(VARDADIENIAI_BUILD_TESTS)
        add_executable(test_vardadieniai test/test_vardadieniai.c)
        target_link_libraries(test_vardadieniai vardadieniai)
    endif()

    include(GNUInstallDirs)
    include(CMakePackageConfigHelpers)
    install(TARGETS vardadieniai EXPORT vardadieniaiTargets
        ARCHIVE DESTINATION ${CMAKE_INSTALL_LIBDIR}
        LIBRARY DESTINATION ${CMAKE_INSTALL_LIBDIR}
        RUNTIME DESTINATION ${CMAKE_INSTALL_BINDIR})
    install(FILES include/vardadieniai.h DESTINATION ${CMAKE_INSTALL_INCLUDEDIR})
    install(EXPORT vardadieniaiTargets NAMESPACE vardadieniai::
        DESTINATION ${CMAKE_INSTALL_LIBDIR}/cmake/vardadieniai)
    file(WRITE ${CMAKE_CURRENT_BINARY_DIR}/vardadieniaiConfig.cmake
        "include(\"\${CMAKE_CURRENT_LIST_DIR}/vardadieniaiTargets.cmake\")\n")
    write_basic_package_version_file(${CMAKE_CURRENT_BINARY_DIR}/vardadieniaiConfigVersion.cmake
        COMPATIBILITY SameMajorVersion)
    install(FILES ${CMAKE_CURRENT_BINARY_DIR}/vardadieniaiConfig.cmake
        ${CMAKE_CURRENT_BINARY_DIR}/vardadieniaiConfigVersion.cmake
        DESTINATION ${CMAKE_INSTALL_LIBDIR}/cmake/vardadieniai)
endif()
