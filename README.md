# JAVA FRAMEWORKS PROJECT - ANDREW BROWN

## PART C
<strong>Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.</strong>

On mainscreen.html:
* Line 7: Removed redundant "<meta charset=utf-8>" tag
* Line 13: Changed the <title> tag to "Time Flyer Watch Shop"
* Lines 18-21: Changed the header to say "Time Flyer Watch Shop", added a custom image, and centered the image and header
* Line 23: Changed te <h2> tag to "Watch Parts" for added clarification
* Lines 32-33: Modified the button text to read "Add an in-house part" & "Add an outsourced part"
* Lines 45-47: Changed the default text for the <td> elements to "Movement", "$35.00", & "20", respectively. Also concatenated a dollar sign in to the price value
* Line 55: Changed the <h2> tag to say "Watches"
* Line 69: Changed the button text to say "Add a watch"
* Lines 81-83: Changed the default text for the <td> elements to "Automatic", "$59.99", & "10", respectively. Also concatenated a dollar sign in to the price value

## PART D
<strong>Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.</strong>

## PART E
<strong>Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.</strong>

## PART F
<strong>Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:
1) The “Buy Now” button must be next to the buttons that update and delete products.
2) The button should decrement the inventory of that product by one. It should not affect the inventory of the associated parts.
3) Display a message that indicates the success or failure of a purchase.</strong>

## PART G
<strong>Modify the parts to track maximum and minimum inventory by doing the following:
1) Add additional fields to the part entity for maximum and minimum inventory.
2) Modify the sample inventory to include the maximum and minimum fields.
3) Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.
4) Rename the file the persistent storage is saved to.
5) Modify the code to enforce that the inventory is between or at the minimum and maximum value.</strong>

## PART H
<strong>Add validation for between or at the maximum and minimum fields. The validation must include the following:
1) Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.
2) Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.
3) Display error messages when adding and updating parts if the inventory is greater than the maximum.</strong>

## PART I
<strong>Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.</strong>

## PART J
<strong>Remove the class files for any unused validators in order to clean your code.</strong>
