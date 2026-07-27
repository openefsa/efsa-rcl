package table_skeleton;

import java.util.regex.Pattern;

import javax.swing.text.html.HTMLDocument.HTMLReader.SpecialAction;

import xml_catalog_reader.Selection;

/**
 * Single pair (code,label) contained in a {@link TableRow}
 * it represents a single value assigned to a {@link TableColumn}.
 * @author avonva
 *
 */
public class TableCell {
	
	// $
	private static final Pattern SPECIAL_CHAR_PATTERN =
        Pattern.compile("[^\\p{L}\\p{N} _.,/-]");
//        Pattern.compile("[^\\p{L}\\p{N} _().,&\\-<>=/$]");
	
	private boolean changed;
	
	private String code;
	private String label;
	
	public TableCell() {
		this.code = "";
		this.label = "";
		this.changed = true;
	}
	
	public TableCell(String code, String label) {
		this.setCode(code);
		this.setLabel(label);
	}
	
	public TableCell(Selection sel) {
		this.code = sel.getCode();
		this.label = sel.getDescription();
		this.changed = true;
		
		if (code == null)
			code = "";
		
		if (label == null)
			label = "";
	}
	
	
	public void setCode(String code) {

		this.code = code;
		
		// empty code means that we do not
		// need the field => we set the label
		// as code
		if (code == null || code.isEmpty()) {
			
			if (label != null)
				this.code = label;
			else
				this.code = "";
		}
		
		this.changed = true;
	}
	
	public void setLabel(String label) {
		this.label = label;
		
		if (this.label == null)
			this.label = "";
		
		this.changed = true;
	}
	
	public String getCode() {
		return code;
	}
	
	public String getLabel() {
		return label;
	}
	
	public boolean isChanged() {
		return changed;
	}
	
	public void setChanged(boolean changed) {
		this.changed = changed;
	}
	
	/**
	 * Check if the value is empty
	 * @return
	 */
	public boolean isEmpty() {
		return (code == null || code.isEmpty()) && (label == null || label.isEmpty());
	}
	public boolean hasSpecialCharacters() {
		return (label != null && SPECIAL_CHAR_PATTERN.matcher(label).find());
	}
	
	@Override
	public boolean equals(Object arg0) {
		
		if (arg0 instanceof TableCell) {
		
			TableCell other = (TableCell) arg0;
			
			// check code and label
			return (this.getCode().equals(other.getCode())
					&& this.getLabel().equals(other.getLabel()));
		}
		
		return super.equals(arg0);
	}
	
	@Override
	public String toString() {
		return "TableColumnValue: code=" + code + ";label=" + label;
	}
}