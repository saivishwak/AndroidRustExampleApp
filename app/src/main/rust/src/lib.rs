use jni::objects::{JClass, JString};
use jni::sys::{jdouble, jstring};
use jni::JNIEnv;

// This keeps Rust from mangling the name and making it callable from Java.
#[unsafe(no_mangle)]
pub extern "system" fn Java_com_example_myapplication_RustLib_add(
    env: JNIEnv,
    // this is the class that owns our static method. Not strictly needed for this example,
    // but useful if you need to access Java static methods or fields.
    _class: JClass,
    left: jdouble,
    right: jdouble,
) -> jstring {
    // Add the two doubles
    let result: f64 = left + right;
    let result_string = format!("{}", result);

    // Create a new Java string to return
    let output: JString = env
        .new_string(result_string)
        .expect("Couldn't create java string!");

    // Return the raw pointer
    output.as_raw()
}
