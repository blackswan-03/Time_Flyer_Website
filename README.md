# D287: JAVA FRAMEWORKS PROJECT - ANDREW BROWN

## PART C
<strong>Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.</strong>

On mainscreen.html:
* Line 7: Removed redundant meta charset=utf-8 tag
* Line 13: Changed the title tag to "Time Flyer Watch Shop"
* Lines 18-21: Changed the header to say "Time Flyer Watch Shop", added a custom image, and centered the image and header
* Line 23: Changed the h2 tag to "Watch Parts" for added clarification
* Lines 32-33: Modified the button text to read "Add an in-house part" & "Add an outsourced part"
* Lines 45-47: Changed the default text for the td elements to "Movement", "$35.00", & "20", respectively. Also concatenated a dollar sign in to the price value
* Line 55: Changed the h2 tag to say "Watches"
* Line 69: Changed the button text to say "Add a watch"
* Lines 81-83: Changed the default text for the td elements to "Automatic", "$59.99", & "10", respectively. Also concatenated a dollar sign in to the price value

## PART D
<strong>Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.</strong>

On mainscreen.html:
* Lines 17-18: Removed a redundant div tag and simply modified the container div to align desired content in the center. Also changed the image link to refer to a local image file that has been added to the static resources directory
* Line 20: Added the button link to refer the user to the new about.html file.

On about.html (new file):
* Lines 1-13: Added the standard head section for an HTML file in this project. Made sure to add the required meta tags, Bootstrap CSS, and title
* Lines 14-24: Added the body section. Includes:
  * A "container" class to align the content in the center (15)
  * A h1 header (16)
  * A "p" tag providing the text describing the company (17)
  * A button link to take the user back to the main screen (18)
  * Two break lines to space things out (19-20)
  * A new image linked from the static resources folder (21). The image includes a description as well as a proper resizing to fit a maximized window screen.

On AboutController.java (new file):
* Lines 1-5: Standard package and import statements
* Line 6: Controller annotation for Spring to identify the class as a bean
* Lines 7-8: Class declaration
* Line 9: GetMapping annotation so that the about.html file is properly linked to the URL in the browser
* Lines 10-12: "about()" method to take the input from the browser URL and return the "about" template

Note: Two image files (about_image.jpg & mainscreen_image.webp) were added to a new directory (resources/static/images) 

## PART E
<strong>Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.</strong>

On BootStrapData.java:
* Lines 3-12: Added additional necessary imports and removed unnecessary imports
* Line 19: Added an InhousePartRepository object for in-house parts (imported on Line 6)
* Lines 22-27: Added the inhousePartRepository object to the BootStrapData constructor
* Lines 30-110: Implemented the code to add 5 parts and 5 watches on initial startup of the project:
  * 33-77: The conditional "if" statement to prevent duplicate parts after the initial load
    * 36-44: An outsourced "movement" part from Seiko
    * 45-52: An inhouse "Watch Face" part
    * 53-61: An outsourced "LCD Screen" part from Casio
    * 62-69: An inhouse "Casing" part
    * 70-76: An inhouse "Wrist Strap" part
  * 80-102: The conditional "if" statement to prevent duplicate watches after the initial load
    * 83-86: A "Manual" watch
    * 87-90: An "Automatic" watch
    * 91-94: A "quartz" watch
    * 95-98: A "digital" watch
    * 99-101: A "radio-controlled" watch
  * 104-109: Code to print the complete list of parts and products to the console on startup

On application.properties:
* Line 6: Changed the "spring.datasource.url" property to "jdbc:h2:file:~/time-flyer-db-3374"

## PART F
<strong>Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:
1) The “Buy Now” button must be next to the buttons that update and delete products.
2) The button should decrement the inventory of that product by one. It should not affect the inventory of the associated parts.
3) Display a message that indicates the success or failure of a purchase.</strong>

On mainscreen.html:
* Line 86: Added a "Buy Now" button to the Watch table's "Action" column to allow watches to be "purchased" by the user.

On AddProductController.java:
* Lines 39-175: Minor formatting changes that do not affect the functionality of the code
* Lines 176-206: Added a "buyProduct()" method to add functionality to the "Buy Now" buttons on mainscreen.html
  * 177: "GetMapping" annotation to link the button on the html to the method in the controller
  * 178: Method declaration that takes a RequestParam annotated "id" int parameter and a Model parameter
  * 181: Creates a "productService" bean in the Spring context
  * 184: Creates a "product" object from the id value provided via the button from the html
  * 187: Creates a variable to store the inventory value of the product object
  * 190: Verifies if the inventory value is zero - if it is:
    * 192: Returns a new "Failure.html" file to notify the user that the purchase failed
  * 193: If not:
    * 195: Decrements the inventory value by 1
    * 198: Assigns the new value of the product inventory to the product
    * 201: Saves the product object with the new inventory value
    * 204: Returns a new "Success.html" file to notify the user that the purchase was successful

On Failure.html (new file):
* Lines 1-14: Added the standard head tag information, including the meta tags, title, and bootstrap CSS
* Lines 15-23: Added the body tag information, which includes:
  * 16: A container div tag to center the content
  * 17: A h1 header tag for the title
  * 18: A h2 sub-header tag for additional information
  * 19: A button to return the user to the mainscreen page
  * 20: A br break line to space thing out
  * 21: A new image for decorative purposes

On Success.html (new file):
* Almost completely identical to Failure.html, except for:
  * A new title (Line 13)
  * A new h1 header title (Line 17)
  * A new h2 sub-header title (Line 18)

Note: A new "success_failure_image.webp" image file was added to resources/static/images

## PART G
<strong>Modify the parts to track maximum and minimum inventory by doing the following:
1) Add additional fields to the part entity for maximum and minimum inventory.
2) Modify the sample inventory to include the maximum and minimum fields.
3) Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.
4) Rename the file the persistent storage is saved to.
5) Modify the code to enforce that the inventory is between or at the minimum and maximum value.</strong>

On Part.java:
* Line 4: Imported the new "ValidInventory" annotation
* Line 23: Added the new "ValidInventory" annotation to the "Part" class
* Lines 33-36: Added the "minInv" and "maxInv" fields with a "@Min" value constraint to ensure that they are positive numbers
* Line 98-111: Added standard getter and setter methods for the "minInv" and "maxInv" fields

On mainscreen.html:
* Lines 39-40: Added the "Min Inventory" and "Max Inventory" table headers to the parts table
* Lines 49-50: Added the "Min Inventory" and "Max Inventory" table bodies to the parts table

On BootStrapData.java
* Lines 37-85: Set the "Inv", "minInv", and "maxInv" properties for:
  * movement (40-42)
  * face (49-51)
  * screen (60-62)
  * casing (69-71)
  * strap (79-81)
* Lines 37-85: Changed "setId" to "setPartId" on InhouseParts and removed "setId" on OutSourcedParts:
  * movement (43)
  * face (53)
  * screen (63)
  * casing (73)
  * strap (83)

On application.properties:
* Line 6: Changed the "spring.datasource.url" property to "jdbc:h2:file:~/time-flyer-db-3374v1.7"

On InhousePartForm:
* Line 2: Removed a redundant html tag
* Line 7: Changed the title to "Part Form (In-House)"
* Lines 9-13: Added the Bootstrap CSS
* Line 16: Added the centering "container" div class
* Line 17: Changed the h1 header to "Part Details (In-House)"
* Line 18: Removed an unnecessary "}" character
* Line 25: Removed the unnecessary "path="price"" attribute
* Line 28: Removed the unnecessary "path="inv"" attribute
* Lines 31-36: Added the input text boxes for the minInv and maxInv values
* Lines 39-47: Added a div class to display any errors in an unordered list below the text boxes (also removed an unnecessary "p" tag)
* Line 48: Changed the "Link to Main Screen" link to a button with the label "Back to Home"

On OutsourcedPartForm.html
* Almost completely identical to InhousePartForm.html, except for:
  * A new title (Line 7)
  * A new h1 header title (Line 17)
  * An appropriate modification of the form tag (Line 18)
  * Replacing "partId" with "companyName" on the final text box

On InventoryValidator.java (new file):
* Lines 1-13: package and imports
* Line 14: Class declaration implementing the ConstraintValidator interface of type <ValidInventory, Part>
* Lines 17-34: boolean "isValid()" method to ensure inventory value is between the min and max values. Takes "Part" and "constraintValidatorContext" parameters
  * 21-26: If the inventory is too large:
    * Display appropriate error message (23)
    * return false (24)
  * 26-30: If the inventory is too small:
    * Display appropriate error message (28)
    * return false (29)
  * If the inventory is valid, return true (33)

On ValidInventory.java (new file):
* Lines 1-15: package and imports
* Lines 16-18: @Constraint, @Target, and @Retention annotations to properly initialize this annotation
* Line 19: Annotation declaration
* Line 20: Default error message whenever something is wrong with the inventory
* Lines 21-22: Default arrays to hold "groups()" and "payload()" data

## PART H
<strong>Add validation for between or at the maximum and minimum fields. The validation must include the following:
1) Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.
2) Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.
3) Display error messages when adding and updating parts if the inventory is greater than the maximum.</strong>

Note: Steps 1 and 3 were already completed via Step G's creation of InventoryValidator.java & ValidInventory.java.

On productForm.html:
* Line 2: Removed redundant html tag
* Lines 4-5: Spaced out the head's meta tags and marked them with a comment
* Lines 8-12: Added in the Bootstrap CSS used in the other HTML files
* Line 13: Changed the title to "Watch Form" and removed the commented-out meta tag
* Line 16: Added the container div class to center the HTML elements
* Line 17: Changed the h1 header to "Watch Details"
* Line 18: Removed the unnecessary "}" character at the end of the form tag as well as the comment below the tag
* Line 27-31: Removed the unnecessary "p" tag
* Line 32: Added a "Back to Home" button below the "Submit" button to replace the "footer" element
* Line 35: Added a br tag to space things out between the buttons and tables
* Lines 44-45: Added "Min" and "Max" th elements to the "Available Parts" table
* Lines 54-55: Added "minInv" and "maxInv" td elements to the "Available Parts" table
* Lines 68-69: Added "Min" and "Max" th elements to the "Associated Parts" table
* Lines 78-79: Added "minInv" and "maxInv" td elements to the "Associated Parts" table
* Line 85: Removed the "footer" element and replaced it with a closing tag for the "container" div class

On saveproductscreen.html:
* Lines 4-5: Spaced out the head's meta tags and marked them with a comment
* Lines 7-11: Added the standard meta tag and Bootstrap CSS used in the other HTML files
* Line 13: Changed the title to "Watch Save Error"
* Lines 16-23: Modified the body element to include the following:
  * The "container" div class for centering the elements (16)
  * A h1 header reading "ERROR" (17)
  * A h2 sub-header reading "You must save your watch before you can add any parts" (18)
  * A button element to redirect the user back to the mainscreen (19)
  * Two br tags to space things out (20-21)
  * A new image (error_image.jpg) for decorative purposes (22)
  * A closing tag for the "container" div class (23)

On negativeerror.html:
* Almost completely identical to saveproductscreen.html, except for:
  * The title changed to "Negative Error" (Line 13)
  * The h2 sub-header changed to "You cannot delete a part currently being used to make a watch" (Line 18)

On Failure.html (renamed to failure.html):
* Line 21: Added a br tag to space things out
* Line 22: Modified the img tag to accommodate a new "failure_image.jpg" file replacing the old "success_failure_image.webp" file

On Success.html (renamed to success.html):
* Line 21: Added a br tag to space things out
* Line 22: Modified the img tag to accommodate a new "success_image.webp" file replacing the old "success_failure_image.webp" file

On AddProductController.java:
* Lines 195-207: Modified the code to accommodate the file name change of "failure.html" (195) and "success.html" (207)

On InventoryValidator.java:
* Line 23: Changed the error message to read "Inventory value is too large"
* Line 28: Changed the error message to read "Inventory value is too small"

On ValidEnufParts.java (renamed to ValidEnoughParts.java):
* Line 16: Changed the constraint to accommodate the renaming of the "EnoughPartsValidator.java" file (also removed unnecessary "{}")
* Line 17: Removed unnecessary "{}"
* Line 19: Changed the name of the annotation to accommodate the renaming of the "ValidEnoughParts.java" file
* Line 20: Changed the error message to read "There are not enough associated parts in the inventory to make this many watches"
* Line 22: Removed an unnecessary blank line

On EnufPartsValidator.java (renamed to EnoughPartsValidator.java):
* Lines 19-20: Changed the class declaration to accommodate the renaming of the "ValidEnoughParts.java" file and added a new blank line
* Line 25: Changed the "initialize" method declaration to accommodate the renaming of the "ValidEnoughParts.java" file
* Line 32: Removed a redundant, always true "if" statement
* Line 37: Rewrote the "if" statement condition logic to analyze if updating a product lowers a part inventory below its minimum limit and return false if it does
* Line 38: Removed a redundant "return true" statement
* Line 40: Removed a redundant "else" statement

On Product.java:
* Lines 3-21: Changed the import statement (3) and annotation (21) to accommodate the renaming of the "ValidEnoughParts.java" file

Note: Three new image files (error_image.jpg, failure_image.jpg, and success_image.webp) replace the "success_failure_image.webp" file in resources/static/images

## PART I
<strong>Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.</strong>

On PartTest.java:
* Lines 159-168: Added a new "TestMinInv()" test for the "minInv" value in the "Part" object. This test includes:
  * The JUnit "@Test" annotation (160)
  * The standard test method declaration (161)
  * The declaration of a local "min" int value assigned the value of 5 (162)
  * Calling the "setMinInv()" method with "min" as the parameter on the "partIn" Part object declared at the beginning of the test class (163)
  * Calling the "assertEquals()" method to ensure that the "min" value is equal to the value returned by partIn's "getMinInv()" method (164)
  * Calling the "setMinInv()" method with "min" as the parameter on the "partOut" Part object declared at the beginning of the test class (165)
  * Calling the "assertEquals()" method to ensure that the "min" value is equal to the value returned by partOut's "getMinInv()" method (166)
* Lines 169-176: Added a new "TestMaxInv()" test for the "maxInv" value in the "Part" object. This test includes:
  * The JUnit "@Test" annotation (169)
  * The standard test method declaration (170)
  * The declaration of a local "max" int value assigned the value of 500 (171)
  * Calling the "setMaxInv()" method with "max" as the parameter on the "partIn" Part object declared at the beginning of the test class (172)
  * Calling the "assertEquals()" method to ensure that the "max" value is equal to the value returned by partIn's "getMaxInv()" method (173)
  * Calling the "setMaxInv()" method with "max" as the parameter on the "partOut" Part object declared at the beginning of the test class (174)
  * Calling the "assertEquals()" method to ensure that the "max" value is equal to the value returned by partOut's "getMaxInv()" method (175)

## PART J
<strong>Remove the class files for any unused validators in order to clean your code.</strong>

Removed DeletePartValidator.java