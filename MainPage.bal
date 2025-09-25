<?xml version="1.0" encoding="utf-8"?>
<ScrollView
    android:layout_width="fill_parent"
    android:layout_height="fill_parent"
    android:fillViewport="true"
    android:scrollbars="none">
    
    <LinearLayout
        android:layout_width="fill_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:background="#FFFFFF">
        
        <!-- Header Banner -->
        <Panel
            android:id="@+id/pnlHeader"
            android:layout_width="fill_parent"
            android:layout_height="120dip"
            android:background="#003BA5"
            android:layout_marginBottom="0dip">
            
            <LinearLayout
                android:layout_width="fill_parent"
                android:layout_height="fill_parent"
                android:orientation="horizontal"
                android:padding="16dip"
                android:gravity="center_vertical">
                
                <!-- Left Side - Text Content -->
                <LinearLayout
                    android:layout_width="0dip"
                    android:layout_height="wrap_content"
                    android:layout_weight="1"
                    android:orientation="vertical"
                    android:layout_marginRight="16dip">
                    
                    <!-- Main Title -->
                    <Label
                        android:id="@+id/lblTitle"
                        android:layout_width="wrap_content"
                        android:layout_height="wrap_content"
                        android:text="eBOSS Tacloban"
                        android:textSize="24sp"
                        android:textColor="#FFFFFF"
                        android:textStyle="bold"
                        android:layout_marginBottom="4dip" />
                    
                    <!-- Subtitle -->
                    <Label
                        android:id="@+id/lblSubtitle"
                        android:layout_width="wrap_content"
                        android:layout_height="wrap_content"
                        android:text="Electronic Business One-Stop-Shop"
                        android:textSize="14sp"
                        android:textColor="#FFFFFF"
                        android:alpha="0.9" />
                    
                </LinearLayout>
                
                <!-- Right Side - City of Tacloban Logo -->
                <ImageView
                    android:id="@+id/imgCityLogo"
                    android:layout_width="80dip"
                    android:layout_height="80dip"
                    android:layout_gravity="center_vertical"
                    android:src="@drawable/city_of_tacloban_logo"
                    android:scaleType="fitCenter" />
                
            </LinearLayout>
            
        </Panel>
        
        <!-- Content Area (will be filled with other components) -->
        <LinearLayout
            android:layout_width="fill_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:padding="16dip">
            
            <!-- Placeholder for future content -->
            <Label
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="Content will be added here..."
                android:textSize="16sp"
                android:textColor="#666666"
                android:layout_gravity="center"
                android:layout_marginTop="50dip" />
            
        </LinearLayout>
        
    </LinearLayout>
    
</ScrollView>
